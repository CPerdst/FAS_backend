package com.l1akr.fas_user.service;

import fas.user.User;
import fas.user.UserServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class UserGrpcServiceImpl extends UserServiceGrpc.UserServiceImplBase {

    @Override
    public void getUserByTelephone(User.GetUserByTelephoneRequest request,
                                   StreamObserver<User.GetUserByTelephoneResponse> responseObserver) {
        User.GetUserByTelephoneResponse response = User.GetUserByTelephoneResponse.newBuilder()
                .setUser(User.UserDTO.newBuilder()
                        .setId("1")
                        .setPassword("asd")
                        .setUsername("das")
                        .setTelephone("123456789")
                        .build())
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

}
