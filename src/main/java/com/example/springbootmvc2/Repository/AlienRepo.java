package com.example.springbootmvc2.Repository;

import com.example.springbootmvc2.model.Alien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlienRepo extends JpaRepository<Alien,Integer> {


    void removeAlienByAid(int aid);
}
