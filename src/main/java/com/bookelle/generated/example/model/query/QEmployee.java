package com.bookelle.generated.example.model.query;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.dsl.*;
import com.bookelle.model.Appointment;
import com.bookelle.model.Employee;
import com.bookelle.model.QAppointment;
import com.bookelle.model.QClinic;
import com.bookelle.model.QPerson;
import com.bookelle.model.Role;

import javax.annotation.processing.Generated;

import static com.querydsl.core.types.PathMetadataFactory.forVariable;


/**
 * QEmployee is a Querydsl query type for Employee
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEmployee extends EntityPathBase<Employee> {

    private static final long serialVersionUID = 875814721L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final com.bookelle.model.QEmployee employee = new com.bookelle.model.QEmployee("employee");

    public final QPerson _super = new QPerson(this);

    public final QClinic clinic;


    public final DatePath<java.time.LocalDate> dateOfBirth = _super.dateOfBirth;


    public final StringPath email = _super.email;

    public final SetPath<Appointment, QAppointment> employeeAppointments = this.<Appointment, QAppointment>createSet("employeeAppointments", Appointment.class, QAppointment.class, PathInits.DIRECT2);


    public final StringPath firstName = _super.firstName;


    public final NumberPath<Integer> id = _super.id;

    public final StringPath lastName = _super.lastName;


    public final StringPath phoneNumber = _super.phoneNumber;

    public final EnumPath<Role> role = createEnum("role", Role.class);

    public final StringPath type = _super.type;


    public final NumberPath<Long> version = _super.version;

    public QEmployee(String variable) {
        this(Employee.class, forVariable(variable), INITS);
    }

    public QEmployee(Path<? extends Employee> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QEmployee(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QEmployee(PathMetadata metadata, PathInits inits) {
        this(Employee.class, metadata, inits);
    }

    public QEmployee(Class<? extends Employee> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.clinic = inits.isInitialized("clinic") ? new QClinic(forProperty("clinic")) : null;
    }

}

