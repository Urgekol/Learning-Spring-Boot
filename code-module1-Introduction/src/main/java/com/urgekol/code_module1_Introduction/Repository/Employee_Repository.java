package com.urgekol.code_module1_Introduction.Repository;

import com.urgekol.code_module1_Introduction.Entities.Employee_Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Employee_Repository extends JpaRepository<Employee_Entity, Integer>
{                                                                           // Integer ~ for primary key

}