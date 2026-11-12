package dev.dankov.pipeline.pipe

import com.cloudbees.groovy.cps.NonCPS

interface PullRequestStatusCheck extends Serializable {
    String getValue()
}
