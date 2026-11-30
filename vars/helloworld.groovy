def call(){
    sh """

        whoami
        curl ifconfig.me
        docker --verison
        echo "Hello from Shared Libraries"
        
    """
}