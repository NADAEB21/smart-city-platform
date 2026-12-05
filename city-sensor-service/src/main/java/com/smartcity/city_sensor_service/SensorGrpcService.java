package com.smartcity.city_sensor_service;

//necessary imports 
import com.smartcity.sensor.grpc.SensorServiceGrpc;
import com.smartcity.sensor.grpc.TrafficRequest;
import com.smartcity.sensor.grpc.TrafficReply;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

// Annotate the class to indicate it's a gRPC service
@GrpcService
public class SensorGrpcService extends SensorServiceGrpc.SensorServiceImplBase {
    @Override
    public void getTrafficData(TrafficRequest request, StreamObserver<TrafficReply> responseObserver) {
        // Logic to return data
        TrafficReply reply = TrafficReply.newBuilder()
                .setStatus("HEAVY_TRAFFIC")
                .setVehicleCount(250)
                .build();

        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }

}
