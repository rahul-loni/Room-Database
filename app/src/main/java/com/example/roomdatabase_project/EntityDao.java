package com.example.roomdatabase_project;

import java.util.List;

public interface  EntityDao {
    static void insert(Entity entity);

    List<Entity> getAllUsers();
}
