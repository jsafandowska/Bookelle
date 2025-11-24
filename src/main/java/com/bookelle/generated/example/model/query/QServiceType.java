package com.bookelle.generated.example.model.query;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.dsl.*;
import com.bookelle.model.Appointment;
import com.bookelle.model.ServiceType;

import javax.annotation.processing.Generated;

import static com.querydsl.core.types.PathMetadataFactory.forVariable;


/**
 * QServiceType is a Querydsl query type for ServiceType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceType extends EntityPathBase<ServiceType> {

    private static final long serialVersionUID = 922632732L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QServiceType serviceType = new QServiceType("serviceType");

    public final SetPath<Appointment, QAppointment> appointments = this.<Appointment, QAppointment>createSet("appointments", Appointment.class, QAppointment.class, PathInits.DIRECT2);

    public final QClinic clinic;

    public final StringPath description = createString("description");

    public final NumberPath<Integer> durationMinutes = createNumber("durationMinutes", Integer.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public final NumberPath<java.math.BigDecimal> price = createNumber("price", java.math.BigDecimal.class);

    public QServiceType(String variable) {
        this(ServiceType.class, forVariable(variable), INITS);
    }

    public QServiceType(Path<? extends ServiceType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QServiceType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QServiceType(PathMetadata metadata, PathInits inits) {
        this(ServiceType.class, metadata, inits);
    }

    public QServiceType(Class<? extends ServiceType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.clinic = inits.isInitialized("clinic") ? new QClinic(forProperty("clinic")) : null;
    }

}

