package com.example.lab4

class AppRepository(private val dao: AppDao) {

    fun subjects() = dao.getSubjects()
    fun labs(subjectId: Long) = dao.getLabsForSubject(subjectId)

    suspend fun addSubject(title: String) =
        dao.insertSubject(SubjectEntity(title = title))

    suspend fun addLab(subjectId: Long, title: String) =
        dao.insertLab(LabEntity(subjectId = subjectId, title = title))

    suspend fun updateLab(lab: LabEntity) = dao.updateLab(lab)
}
