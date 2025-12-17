package com.myorg;

import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
// import software.amazon.awscdk.Duration;
// import software.amazon.awscdk.services.sqs.Queue;
import software.amazon.awscdk.services.dynamodb.*;
import software.amazon.awscdk.Duration;
import software.amazon.awscdk.RemovalPolicy;


public class OrderCdkProjectStack extends Stack {
    public OrderCdkProjectStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public OrderCdkProjectStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

       Table orderTable = Table.Builder.create(this, "OrdersTable")
        .tableName("Orders")
        .partitionKey(Attribute.builder()
                .name("orderId")
                .type(AttributeType.STRING)
                .build())
        .billingMode(BillingMode.PAY_PER_REQUEST)
        .removalPolicy(RemovalPolicy.DESTROY) // for learning only
        .build();
    }
}
