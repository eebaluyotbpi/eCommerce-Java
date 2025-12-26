package com.loose.coupling;

public class PostgreDB implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "PostgresDB";
    }

}
