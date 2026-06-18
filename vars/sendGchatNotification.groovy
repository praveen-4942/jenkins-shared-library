def call(message) {

    withCredentials([
        string(credentialsId: 'gchat-webhook-url',
               variable: 'WEBHOOK_URL')
    ]) {

        sh """
        curl -X POST \
        -H 'Content-Type: application/json' \
        -d '{"text":"${message}"}' \
        "$WEBHOOK_URL"
        """

    }

}