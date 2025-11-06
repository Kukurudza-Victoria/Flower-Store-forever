package ua.edu.ucu.apps.repositorie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ua.edu.ucu.apps.model.Flower;

@Repository
public interface FlowerRepository extends JpaRepository<Flower, Integer> {
    
}