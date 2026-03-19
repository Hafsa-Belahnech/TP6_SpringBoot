package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


//Interface pour l'accès au données
@Repository
public interface UserRepository extends CrudRepository<User, Long> {}


//CrudRepository permet à Spring  Data JPA de fournire des implémentations des méthodes CRUD du référentiel
//JpaRepository -> PagingAndSortingRepository -> CrudRepositor
//CrudRepository -> des fonctions CRUD
//PagingAndSortingRepository -> des méthodes pour effectuer la pagination et le tri des enregistrements
//JpaRepository -> certaines méthodes liées à JPA telles que le vidage du contexte de persistance et la suppression d'enregistrements dans un lot