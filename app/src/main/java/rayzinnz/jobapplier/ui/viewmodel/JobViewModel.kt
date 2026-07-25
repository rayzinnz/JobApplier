package rayzinnz.jobapplier.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rayzinnz.jobapplier.data.repository.LlmRepository
import rayzinnz.jobapplier.util.HtmlGenerator
import rayzinnz.jobapplier.util.MarkdownConverter
import rayzinnz.jobapplier.util.PdfGenerator
import javax.inject.Inject

@HiltViewModel
class JobViewModel @Inject constructor(
    private val llmRepository: LlmRepository,
    private val pdfGenerator: PdfGenerator
) : ViewModel() {

    private val _jobAdvertHtml = MutableStateFlow("")
    val jobAdvertHtml = _jobAdvertHtml.asStateFlow()

    private val _jobAdvertMarkdown = MutableStateFlow("")
    val jobAdvertMarkdown = _jobAdvertMarkdown.asStateFlow()

    private val _generatedPrompt = MutableStateFlow("")
    val generatedPrompt = _generatedPrompt.asStateFlow()

    private val _llmResponse = MutableStateFlow("")
    val llmResponse = _llmResponse.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun updateJobAdvertHtml(html: String) {
        _jobAdvertHtml.value = html
        _jobAdvertMarkdown.value = MarkdownConverter.fromHtml(html)
    }

    fun updateJobAdvertMarkdown(markdown: String) {
        _jobAdvertMarkdown.value = markdown
    }

    fun updateLlmResponse(response: String) {
        _llmResponse.value = response
    }

    fun preparePrompt(documentType: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val prompt = llmRepository.generatePrompt(documentType, _jobAdvertMarkdown.value)
            _generatedPrompt.value = prompt
            _isLoading.value = false
        }
    }

    fun generateAndSend(documentType: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val prompt = llmRepository.generatePrompt(documentType, _jobAdvertMarkdown.value)
            _generatedPrompt.value = prompt
            
            llmRepository.callLlm(prompt).onSuccess {
                _llmResponse.value = it
            }.onFailure {
                _llmResponse.value = "Error: ${it.message}"
            }
            _isLoading.value = false
        }
    }

    fun sendToLlm() {
        viewModelScope.launch {
            _isLoading.value = true
            llmRepository.callLlm(_generatedPrompt.value).onSuccess {
                _llmResponse.value = it
            }.onFailure {
                _llmResponse.value = "Error: ${it.message}"
            }
            _isLoading.value = false
        }
    }

    fun saveAsPdf(scalePercentage: Int) {
        val scaleFactor = scalePercentage / 100f
        val htmlBody = HtmlGenerator.toHtml(_llmResponse.value)
        val styledHtml = HtmlGenerator.wrapInStyledHtml(htmlBody, scaleFactor)
        
        pdfGenerator.generatePdf(styledHtml, "JobDocument") { file ->
            // Handle completion if needed
        }
    }
}
