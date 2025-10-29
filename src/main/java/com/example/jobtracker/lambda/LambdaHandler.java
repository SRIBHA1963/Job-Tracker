package com.example.jobtracker.lambda;

import com.amazonaws.serverless.exceptions.ContainerInitializationException;
import com.amazonaws.serverless.proxy.AwsProxyRequest;
import com.amazonaws.serverless.proxy.AwsProxyResponse;
import com.amazonaws.serverless.proxy.spring.SpringBootLambdaContainerHandler;
import com.amazonaws.serverless.proxy.spring.SpringBootProxyHandlerBuilder;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.example.jobtracker.JobTrackerApplication;

/**
 * Entry point for AWS Lambda.
 * Maps HTTP requests from Lambda Function URL into Spring MVC controllers.
 */
public class LambdaHandler implements RequestHandler<AwsProxyRequest, AwsProxyResponse> {

    private static final SpringBootLambdaContainerHandler<AwsProxyRequest, AwsProxyResponse> handler;

    static {
        try {
            handler = new SpringBootProxyHandlerBuilder()
                    .defaultProxy() // tells the builder to expect HTTP-style Lambda events
                    .asyncInit()    // lazy init for cold start performance
                    .springBootApplication(JobTrackerApplication.class)
                    .buildAndInitialize();
        } catch (ContainerInitializationException e) {
            throw new RuntimeException("Could not initialize Spring context", e);
        }
    }

    @Override
    public AwsProxyResponse handleRequest(AwsProxyRequest awsProxyRequest, Context context) {
        // forward the Lambda event to Spring and return the HTTP-style response
        return handler.proxy(awsProxyRequest, context);
    }
}