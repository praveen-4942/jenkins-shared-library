def call() {

    sh '''
    sed "s|IMAGE_NAME|$AWS_ACCOUNT_ID.dkr.ecr.$AWS_REGION.amazonaws.com/$IMAGE_REPO:$IMAGE_TAG|g" deployment.yaml \
    | sed "s|REPLICA_COUNT|$REPLICAS|g" \
    > deployment-temp.yaml

    kubectl apply -f deployment-temp.yaml -n $NAMESPACE
    '''

}