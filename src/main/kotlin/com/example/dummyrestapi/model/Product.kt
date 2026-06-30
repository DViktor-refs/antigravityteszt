package com.example.dummyrestapi.model

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "products")
@JsonIgnoreProperties(ignoreUnknown = true)
class Product {
    @Id
    var id: Long? = null

    var title: String? = null
    
    @Column(length = 2000)
    var description: String? = null
    
    var category: String? = null
    var price: Double? = null
    var discountPercentage: Double? = null
    var rating: Double? = null
    var stock: Int? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var tags: List<String> = mutableListOf()

    var brand: String? = null
    var sku: String? = null
    var weight: Double? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var dimensions: Dimensions? = null

    var warrantyInformation: String? = null
    var shippingInformation: String? = null
    var availabilityStatus: String? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var reviews: List<Review> = mutableListOf()

    var returnPolicy: String? = null
    var minimumOrderQuantity: Int? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var meta: Meta? = null

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var images: List<String> = mutableListOf()

    var thumbnail: String? = null
}

@JsonIgnoreProperties(ignoreUnknown = true)
data class Dimensions(
    val width: Double? = null,
    val height: Double? = null,
    val depth: Double? = null
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Review(
    val rating: Int? = null,
    val comment: String? = null,
    val date: String? = null,
    val reviewerName: String? = null,
    val reviewerEmail: String? = null
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Meta(
    val createdAt: String? = null,
    val updatedAt: String? = null,
    val barcode: String? = null,
    val qrCode: String? = null
)
