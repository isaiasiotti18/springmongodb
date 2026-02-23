package br.isaiasiotti.springmongodb.repository;

import java.io.Serializable;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.isaiasiotti.springmongodb.domain.User;

@Repository
public interface UserRepository extends MongoRepository<User, Serializable> {

}
