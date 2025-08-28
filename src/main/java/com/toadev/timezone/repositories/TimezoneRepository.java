package com.toadev.timezone.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.toadev.timezone.entities.Timezone;
import org.springframework.stereotype.Repository;


public interface TimezoneRepository extends JpaRepository<Timezone, Long> {
}
