package service;

import model.Group;
import model.User;

import java.util.HashMap;
import java.util.Map;

public class GroupService {

    private final Map<String, Group> groups = new HashMap<>();

    public Group createGroup(String groupId, String groupName) {
        Group group = new Group(groupId, groupName);
        groups.put(groupId, group);
        return group;
    }

    public void addMember(Group group, User user) {
        group.addMember(user);
    }

    public Group getGroup(String groupId) {
        return groups.get(groupId);
    }
}
