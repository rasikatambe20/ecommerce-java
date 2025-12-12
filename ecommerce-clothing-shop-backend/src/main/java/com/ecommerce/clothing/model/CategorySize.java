package com.ecommerce.clothing.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
@Entity
public class CategorySize {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String size; // e.g. "XS", "M", "L", "28", "32"

	private String description; // e.g. "Extra Small", "Waist 28 inches"

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "category_id", nullable = false)
	private Category category;

	@Transient
	private int categoryId;

}
