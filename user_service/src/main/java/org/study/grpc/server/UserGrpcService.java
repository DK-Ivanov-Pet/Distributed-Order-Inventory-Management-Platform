package org.study.grpc.server;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.study.dto.UserAddressDtoRs;
import org.study.grpc.user_service.GetUserAddressRequest;
import org.study.grpc.user_service.GetUserAddressResponse;
import org.study.grpc.user_service.UserExistsRequest;
import org.study.grpc.user_service.UserExistsResponse;
import org.study.grpc.user_service.UserServiceGrpc;
import org.study.service.UserAddressService;
import org.study.service.UserService;

@GrpcService
@RequiredArgsConstructor
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final UserService userService;
    private final UserAddressService userAddressService;

    public void userExists(UserExistsRequest request,
                           StreamObserver<UserExistsResponse> responseObserver) {
        boolean exists = userService.existsById(request.getUserId());

        UserExistsResponse response = UserExistsResponse.newBuilder().setExists(exists).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    /**
     */
    public void getDefaultUserAddress(GetUserAddressRequest request,
                                      StreamObserver<GetUserAddressResponse> responseObserver) {
        UserAddressDtoRs address = userAddressService.getDefaultAddressByUserId(request.getUserId());

        GetUserAddressResponse response = GetUserAddressResponse.newBuilder()
                .setAddressLine(address.getAddressLine())
                .setCity(address.getCity())
                .setCountry(address.getCountry())
                .setPostalCode(address.getPostalCode())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

}
