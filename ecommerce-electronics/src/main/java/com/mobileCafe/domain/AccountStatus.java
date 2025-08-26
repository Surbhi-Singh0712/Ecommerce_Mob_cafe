package com.mobileCafe.domain;

public enum AccountStatus {
    PENDING_VERIFICATION, //account created but not verified
    ACTIVE,               //account is active
    SUSPENDED,            //account is temporarily suspended,due to violation of policies
    DEACTIVATED,          //account is deactivated, user may have done this
    BANNED,               // account permanently banned due to server violation
    CLOSED                // account permanently closed, may be due to user request

}
