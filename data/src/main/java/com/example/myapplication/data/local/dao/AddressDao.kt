package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.AddressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AddressDao {
    @Query("SELECT * FROM addresses WHERE userId = :userId")
    fun getAddressesByUserId(userId: String): Flow<List<AddressEntity>>
    
    @Query("SELECT * FROM addresses WHERE userId = :userId AND type = :type")
    fun getAddressesByUserIdAndType(userId: String, type: String): Flow<List<AddressEntity>>
    
    @Query("SELECT * FROM addresses WHERE id = :addressId")
    suspend fun getAddressById(addressId: String): AddressEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAddress(address: AddressEntity)
    
    @Update
    suspend fun updateAddress(address: AddressEntity)
    
    @Delete
    suspend fun deleteAddress(address: AddressEntity)
    
    @Query("DELETE FROM addresses WHERE userId = :userId")
    suspend fun deleteAddressesByUserId(userId: String)
}
