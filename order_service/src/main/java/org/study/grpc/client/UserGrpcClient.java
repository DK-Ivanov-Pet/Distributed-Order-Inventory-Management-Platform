package org.study.grpc.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.grpc.user_service.GetUserAddressRequest;
import org.study.grpc.user_service.GetUserAddressResponse;
import org.study.grpc.user_service.UserExistsRequest;
import org.study.grpc.user_service.UserExistsResponse;
import org.study.grpc.user_service.UserServiceGrpc;

@Service
public class UserGrpcClient {

    @GrpcClient("user-service")
    private UserServiceGrpc.UserServiceBlockingStub userStub;

    public boolean userExists(long userId) {
        UserExistsRequest request = UserExistsRequest.newBuilder()
                .setUserId(userId)
                .build();

        UserExistsResponse response = userStub.userExists(request);
        return response.getExists();
    }

    public GetUserAddressResponse getDefaultUserAddress(long userId) {
        GetUserAddressRequest request = GetUserAddressRequest.newBuilder()
                .setUserId(userId)
                .build();

        return userStub.getDefaultUserAddress(request);
    }
}
