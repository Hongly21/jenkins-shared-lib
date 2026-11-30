@Library('jenkins-shared-lib@master')
pipeline{


    agent any 
    stages{
        stage("Test"){
            steps {
                script{
                    helloWorld()
                }
            }
        }
    }
}