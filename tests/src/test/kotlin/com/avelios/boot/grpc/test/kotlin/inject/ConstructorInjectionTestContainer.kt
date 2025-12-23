package com.avelios.boot.grpc.test.kotlin.inject

import io.grpc.Channel
import com.avelios.boot.grpc.client.inject.GrpcClient
import com.avelios.boot.grpc.test.inject.CustomGrpc
import com.avelios.boot.grpc.test.proto.TestServiceGrpc
import com.avelios.boot.grpc.test.proto.TestServiceGrpc.TestServiceBlockingStub
import org.springframework.stereotype.Component

/**
 * A client stubs bean container for testing constructor inject
 */
@Component
class ConstructorInjectionTestContainer(

    @GrpcClient("test")
    val channel: Channel,

    @GrpcClient("test")
    val stub: TestServiceGrpc.TestServiceStub,

    @GrpcClient("test")
    val blockingStub: TestServiceBlockingStub,

    @GrpcClient("test")
    val futureStubForClientTest: TestServiceGrpc.TestServiceFutureStub,

    @GrpcClient("anotherTest")
    val anotherBlockingStub: TestServiceBlockingStub,

    @GrpcClient("unnamed")
    val unnamedTestServiceBlockingStub: TestServiceBlockingStub,

    @GrpcClient("test")
    val anotherServiceClientBean: CustomGrpc.FactoryMethodAccessibleStub,
)