package com.witdata.grpc.gen.docker;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.0)",
    comments = "Source: docker.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DockerGrpc {

  private DockerGrpc() {}

  public static final String SERVICE_NAME = "docker.Docker";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<ExecRequest,
      ExecReply> getExecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Exec",
      requestType = ExecRequest.class,
      responseType = ExecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<ExecRequest,
      ExecReply> getExecMethod() {
    io.grpc.MethodDescriptor<ExecRequest, ExecReply> getExecMethod;
    if ((getExecMethod = DockerGrpc.getExecMethod) == null) {
      synchronized (DockerGrpc.class) {
        if ((getExecMethod = DockerGrpc.getExecMethod) == null) {
          DockerGrpc.getExecMethod = getExecMethod =
              io.grpc.MethodDescriptor.<ExecRequest, ExecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Exec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ExecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ExecReply.getDefaultInstance()))
              .setSchemaDescriptor(new DockerMethodDescriptorSupplier("Exec"))
              .build();
        }
      }
    }
    return getExecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.witdata.grpc.gen.docker.HealthCheckRequest,
      com.witdata.grpc.gen.docker.HealthCheckResponse> getCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Check",
      requestType = com.witdata.grpc.gen.docker.HealthCheckRequest.class,
      responseType = com.witdata.grpc.gen.docker.HealthCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.witdata.grpc.gen.docker.HealthCheckRequest,
      com.witdata.grpc.gen.docker.HealthCheckResponse> getCheckMethod() {
    io.grpc.MethodDescriptor<com.witdata.grpc.gen.docker.HealthCheckRequest, com.witdata.grpc.gen.docker.HealthCheckResponse> getCheckMethod;
    if ((getCheckMethod = DockerGrpc.getCheckMethod) == null) {
      synchronized (DockerGrpc.class) {
        if ((getCheckMethod = DockerGrpc.getCheckMethod) == null) {
          DockerGrpc.getCheckMethod = getCheckMethod =
              io.grpc.MethodDescriptor.<com.witdata.grpc.gen.docker.HealthCheckRequest, com.witdata.grpc.gen.docker.HealthCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Check"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.witdata.grpc.gen.docker.HealthCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.witdata.grpc.gen.docker.HealthCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DockerMethodDescriptorSupplier("Check"))
              .build();
        }
      }
    }
    return getCheckMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DockerStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DockerStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DockerStub>() {
        @Override
        public DockerStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DockerStub(channel, callOptions);
        }
      };
    return DockerStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DockerBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DockerBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DockerBlockingStub>() {
        @Override
        public DockerBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DockerBlockingStub(channel, callOptions);
        }
      };
    return DockerBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DockerFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DockerFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DockerFutureStub>() {
        @Override
        public DockerFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DockerFutureStub(channel, callOptions);
        }
      };
    return DockerFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default io.grpc.stub.StreamObserver<ExecRequest> exec(
        io.grpc.stub.StreamObserver<ExecReply> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getExecMethod(), responseObserver);
    }

    /**
     */
    default void check(com.witdata.grpc.gen.docker.HealthCheckRequest request,
        io.grpc.stub.StreamObserver<com.witdata.grpc.gen.docker.HealthCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Docker.
   */
  public static abstract class DockerImplBase
      implements io.grpc.BindableService, AsyncService {

    @Override public final io.grpc.ServerServiceDefinition bindService() {
      return DockerGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Docker.
   */
  public static final class DockerStub
      extends io.grpc.stub.AbstractAsyncStub<DockerStub> {
    private DockerStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected DockerStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DockerStub(channel, callOptions);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<ExecRequest> exec(
        io.grpc.stub.StreamObserver<ExecReply> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getExecMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void check(com.witdata.grpc.gen.docker.HealthCheckRequest request,
        io.grpc.stub.StreamObserver<com.witdata.grpc.gen.docker.HealthCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Docker.
   */
  public static final class DockerBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<DockerBlockingStub> {
    private DockerBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected DockerBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DockerBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.witdata.grpc.gen.docker.HealthCheckResponse check(com.witdata.grpc.gen.docker.HealthCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Docker.
   */
  public static final class DockerFutureStub
      extends io.grpc.stub.AbstractFutureStub<DockerFutureStub> {
    private DockerFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected DockerFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DockerFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.witdata.grpc.gen.docker.HealthCheckResponse> check(
        com.witdata.grpc.gen.docker.HealthCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CHECK = 0;
  private static final int METHODID_EXEC = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHECK:
          serviceImpl.check((com.witdata.grpc.gen.docker.HealthCheckRequest) request,
              (io.grpc.stub.StreamObserver<com.witdata.grpc.gen.docker.HealthCheckResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @Override
    @SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_EXEC:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.exec(
              (io.grpc.stub.StreamObserver<ExecReply>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getExecMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              ExecRequest,
              ExecReply>(
                service, METHODID_EXEC)))
        .addMethod(
          getCheckMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.witdata.grpc.gen.docker.HealthCheckRequest,
              com.witdata.grpc.gen.docker.HealthCheckResponse>(
                service, METHODID_CHECK)))
        .build();
  }

  private static abstract class DockerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DockerBaseDescriptorSupplier() {}

    @Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return DockerProto.getDescriptor();
    }

    @Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Docker");
    }
  }

  private static final class DockerFileDescriptorSupplier
      extends DockerBaseDescriptorSupplier {
    DockerFileDescriptorSupplier() {}
  }

  private static final class DockerMethodDescriptorSupplier
      extends DockerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DockerMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (DockerGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DockerFileDescriptorSupplier())
              .addMethod(getExecMethod())
              .addMethod(getCheckMethod())
              .build();
        }
      }
    }
    return result;
  }
}
