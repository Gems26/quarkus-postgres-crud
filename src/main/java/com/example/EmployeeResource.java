
package com.example;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    @POST
    @Transactional
    public Employee create(Employee emp) {
        emp.persist();
        return emp;
    }

    @GET
    public List<Employee> getAll() {
        return Employee.listAll();
    }

    @GET
    @Path("/{id}")
    public Employee getById(@PathParam("id") Long id) {
        return Employee.findById(id);
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Employee update(@PathParam("id") Long id, Employee emp) {
        Employee entity = Employee.findById(id);
        if (entity == null) throw new NotFoundException();

        entity.name = emp.name;
        entity.role = emp.role;
        entity.salary = emp.salary;

        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Employee.deleteById(id);
    }
}
