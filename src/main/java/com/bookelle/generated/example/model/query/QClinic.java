package com.bookelle.generated.example.model.query;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.dsl.*;
import com.bookelle.model.Appointment;
import com.bookelle.model.Clinic;
import com.bookelle.model.Employee;
import com.bookelle.model.ServiceType;

import javax.annotation.processing.Generated;

import static com.querydsl.core.types.PathMetadataFactory.forVariable;


/**
 * QClinic is a Querydsl query type for Clinic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QClinic extends EntityPathBase<Clinic> {

    private static final long serialVersionUID = 1864308283L;

    public static final QClinic clinic = new QClinic("clinic");

    public final BooleanPath acceptsOnlineReservations = createBoolean("acceptsOnlineReservations");

    public final StringPath address = createString("address");

    public final SetPath<Appointment, QAppointment> appointments = this.<Appointment, QAppointment>createSet("appointments", Appointment.class, QAppointment.class, PathInits.DIRECT2);

    public final StringPath city = createString("city");

    public final StringPath description = createString("description");

    public final StringPath email = createString("email");

    public final SetPath<Employee, QEmployee> employees = this.<Employee, QEmployee>createSet("employees", Employee.class, QEmployee.class, PathInits.DIRECT2);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final StringPath name = createString("name");

    public final StringPath nip = createString("nip");

    public final StringPath phoneNumber = createString("phoneNumber");

    public final SetPath<ServiceType, QServiceType> serviceTypes = this.<ServiceType, QServiceType>createSet("serviceTypes", ServiceType.class, QServiceType.class, PathInits.DIRECT2);

    public final StringPath websiteUrl = createString("websiteUrl");

    public QClinic(String variable) {
        super(Clinic.class, forVariable(variable));
    }

    public QClinic(Path<? extends Clinic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QClinic(PathMetadata metadata) {
        super(Clinic.class, metadata);
    }

}

