package org.study.grpc.client;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.study.dto.UserInfoDto;
import org.study.grpc.user_service.GetUserAddressRequest;
import org.study.grpc.user_service.GetUserAddressResponse;
import org.study.grpc.user_service.GetUserInfoRequest;
import org.study.grpc.user_service.GetUserInfoResponse;
import org.study.grpc.user_service.UserExistsRequest;
import org.study.grpc.user_service.UserExistsResponse;
import org.study.grpc.user_service.UserServiceGrpc;

/**
 * gRPC-клиент для взаимодействия с User Service.
 * Используется для проверки существования пользователя
 * и получения его данных.
 */
@Service
public class UserGrpcClient {

    @GrpcClient("user-service")
    private UserServiceGrpc.UserServiceBlockingStub userStub;


    /**
     * Проверяет существование пользователя.
     *
     * @param userId идентификатор пользователя
     * @return true если пользователь существует
     */
    public boolean userExists(long userId) {
        UserExistsRequest request = UserExistsRequest.newBuilder()
                .setUserId(userId)
                .build();

        UserExistsResponse response = userStub.userExists(request);

        return response.getExists();
    }

    /**
     * Получает адрес пользователя по умолчанию.
     *
     * @param userId идентификатор пользователя
     * @return ответ с адресом пользователя
     */
    public GetUserAddressResponse getDefaultUserAddress(long userId) {
        GetUserAddressRequest request = GetUserAddressRequest.newBuilder()
                .setUserId(userId)
                .build();

        return userStub.getDefaultUserAddress(request);
    }

    /**
     * Получает основную информацию о пользователе.
     *
     * @param userId идентификатор пользователя
     * @return DTO с именем и email пользователя
     */
    public UserInfoDto getUserInfo(long userId) {
        GetUserInfoRequest request = GetUserInfoRequest.newBuilder()
                .setUserId(userId)
                .build();

        GetUserInfoResponse userInfo = userStub.getUserInfo(request);

        return new UserInfoDto(userInfo.getName(), userInfo.getEmail());
    }
}
