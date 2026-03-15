package com.example.vinylcollection.data.repository

import com.example.vinylcollection.data.local.RecordDao
import com.example.vinylcollection.data.model.VinylRecord

class VinylRepository(
    private val dao: RecordDao
) {
    fun getAll() = dao.getAll()
    suspend fun insert(record: VinylRecord) = dao.insert(record)
    suspend fun update(record: VinylRecord) = dao.update(record)
    suspend fun delete(record: VinylRecord) = dao.delete(record)
}
