package org.study.grpc.server;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.study.dto.UserAddressDtoRs;
import org.study.dto.UserDtoRs;
import org.study.grpc.user_service.GetUserAddressRequest;
import org.study.grpc.user_service.GetUserAddressResponse;
import org.study.grpc.user_service.GetUserInfoRequest;
import org.study.grpc.user_service.GetUserInfoResponse;
import org.study.grpc.user_service.UserExistsRequest;
import org.study.grpc.user_service.UserExistsResponse;
import org.study.grpc.user_service.UserServiceGrpc;
import org.study.service.UserAddressService;
import org.study.service.UserService;

/**
 * gRPC-сервис для межсервисного взаимодействия.
 * Предоставляет операции проверки пользователя
 * и получения его данных.
 */
@GrpcService
@RequiredArgsConstructor
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final UserService userService;
    private final UserAddressService userAddressService;

    /**
     * Проверяет существование пользователя.
     *
     * @param request gRPC-запрос
     * @param responseObserver observer ответа
     */
    public void userExists(UserExistsRequest request,
                           StreamObserver<UserExistsResponse> responseObserver) {
        boolean exists = userService.existsById(request.getUserId());

        UserExistsResponse response = UserExistsResponse.newBuilder().setExists(exists).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    /**
     * Возвращает адрес пользователя по умолчанию.
     *
     * @param request gRPC-запрос
     * @param responseObserver observer ответа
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

    /**
     * Возвращает основную информацию о пользователе.
     *
     * @param request gRPC-запрос
     * @param responseObserver observer ответа
     */
    public void getUserInfo(GetUserInfoRequest request,
                            StreamObserver<GetUserInfoResponse> responseObserver) {
        UserDtoRs user = userService.findById(request.getUserId());

        GetUserInfoResponse response = GetUserInfoResponse.newBuilder()
                .setEmail(user.getEmail())
                .setName(user.getName())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
