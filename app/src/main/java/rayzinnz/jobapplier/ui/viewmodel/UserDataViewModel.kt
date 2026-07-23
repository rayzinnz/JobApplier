package rayzinnz.jobapplier.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import rayzinnz.jobapplier.data.dao.PromptTemplateDao
import rayzinnz.jobapplier.data.dao.UserDataDao
import rayzinnz.jobapplier.data.entity.PromptTemplate
import rayzinnz.jobapplier.data.entity.UserData
import rayzinnz.jobapplier.data.repository.LlmRepository
import javax.inject.Inject

@HiltViewModel
class UserDataViewModel @Inject constructor(
    private val userDataDao: UserDataDao,
    private val promptTemplateDao: PromptTemplateDao,
    private val llmRepository: LlmRepository
) : ViewModel() {

    val userData = userDataDao.getUserData()
        .map { it?.content ?: "" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    val promptTemplate = promptTemplateDao.getPromptTemplate()
        .map { it?.template ?: llmRepository.getDefaultTemplate() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    fun saveUserData(content: String) {
        viewModelScope.launch {
            userDataDao.insertUserData(UserData(content = content))
        }
    }

    fun savePromptTemplate(template: String) {
        viewModelScope.launch {
            promptTemplateDao.insertPromptTemplate(PromptTemplate(template = template))
        }
    }
}
