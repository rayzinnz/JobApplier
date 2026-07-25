====

Add a new view "Create Docs".
Have two buttons "Create CV" and "Create Cover Letter".
Have a text view that will show the output from the LLM response.

The Create CV button will set document_Type to "CV" and the Create Cover Letter button will set document_type to "Cover Letter".

Clicking one of the buttons will build a prompt from the Template, injecting the document_type, user_data, and job_advert from respective sources.

This prompt will be sent to the provider URI, and the response from that call should appear in the text box.

====

**Overview**
This android app is to streamline the application of jobs.
It should:
	1. take pasted html from website job ads, and convert it to markdown
	2. send a prompt to an LLM based on a template which includes
	  - user data, e.g. about work history
	  - the job advert in markdown
	3. convert the LLM response from markdown to PDF as A4 page. There should be an option to set the percentage size, which will increase\decrease font sizes and spacing that prints to the PDF.
	4. save the PDF to local storage, e.g. Downloads folder on android

**Layout design**
There should be these screens:
	1. A view to paste in job advert html
	2. A place to view the prompt to be sent to the LLM
	3. Output from the LLM, and buttons to save to pdf
	4. A view to see the PDF that was created.
	5. A way to record user CV data and notes as markdown, i.e. a large text entry and save button
	6. A way to edit and record the prompt text
	7. A way to enter and store secure information such as API Key or Cloudflare secret

**Details**

## Storage design

There should be a sqlite database that store the following information:
  - user_data
    This is the information about a user that describes themself, and will be used to send to an LLM
  - prompt_template
    This is the prompt template that will be sent to the LLM. The placeholders for variable text will be `{{document_type}}`, `{{user_data}}` and `{{job_advert}}`.

There also needs to be secure storage of API keys or Cloudflare secrets.
This should be stored as `EncryptedSharedPreferences`. There needs to be a view to allow the user to enter these details.
Under the asuupmtion that providers are OpenAI compatible, here is a list of sensitive information that will need to be stored:
  
  **for commercial LLM providers**
  - Provider Uri
  - API key
  
  **for accessing local LLM via cloudflare**
  - Cloudflare Uri
  - Cloudflare Client Id
  - Cloudflare Client Secret


## record user CV data and notes as markdown

Have a view that is a text view that allows entry of text that will later be injected into an LLM prompt. It should be a simple text box, and can take plain text or markdown text, but does not need to interpret the markdown.
It should be able to save to a sqlite database.

## Step 1: take pasted html from website job ads, and convert it to markdown

There should be a button called "Paste", when clicked takes any "text/html" mimetype clipboard contents and converts it into markdown. The markdown is displayed in a text view.
I've found "io.github.furstenheim" to be a good android library for this.
There should be another buttom called "Copy" which will copy all the markdown contents of the text view into clipboard.
But also this markdown will be injected into the prompt placeholder in the proceeding steps.


## Step 2: send a prompt template + the job advert in markdown to an LLM

Prompt template should be stored in a sqlite database, but has a default template from source code injected into the sqlite database. There should be an extra view to be able to edit this prompt template.
The user should be able to select from 1 of 2 options: [CV, Cover Letter], which maps to placeholder `{{document_type}}`.
The prompt template should be able to take in the job advert markdown from the previous step. The placeholder will be `{{job_advert}}`.
The default prompt template should be:
````
Based on the following About Myself statement and CV Template Items, create a {{document_type}} targeted at the Job Advert. If some of my listed skills are too advanced for the advert, exclude them or reword them to be more suitable so that I do not appear overqualified. Please use UK English, do not use US language or spelling.

```About Myself
{{user_data}}
```

``` Job Advert
{{job_advert}}
```
````

## Step 3: save to PDF
Save the CV or cover letter to PDF to the local device. There should be an option to set the percentage size, which will increase\decrease font sizes and spacing that prints to the PDF. This can then be used later on to upload to a job application website, outside the scope of this app.

