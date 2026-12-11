package com.ksorigy.taskmanagementsystem.security;

import com.ksorigy.taskmanagementsystem.model.Comment;
import com.ksorigy.taskmanagementsystem.model.Project;
import com.ksorigy.taskmanagementsystem.model.Task;
import com.ksorigy.taskmanagementsystem.model.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

@Component
public class AccessValidator {
    private static final String ROLE_ADMIN = "ROLE_ADMIN";

    public boolean isAdmin(User user) {
        return user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(ROLE_ADMIN));
    }

    public boolean isProjectOwner(Project project, User user) {
        return project.getOwner().getId().equals(user.getId());
    }

    public boolean isTaskAssignee(Task task, User user) {
        return task.getAssignee() != null
                && task.getAssignee().getId().equals(user.getId());
    }

    public void validateProjectAccess(Project project, User user) {
        if (!isProjectOwner(project, user) && !isAdmin(user)) {
            throw new AccessDeniedException(
                    "You don`t have permissions to access this project"
            );
        }
    }

    public void validateTaskAccess(Task task, User user) {
        if (!isProjectOwner(task.getProject(), user)
                && !isTaskAssignee(task, user)
                && !isAdmin(user)) {
            throw new AccessDeniedException(
                    "You don`t have permissions to access this project"
            );
        }
    }

    public void validateCommentDeleteAccess(Comment comment, User user) {
        boolean isAuthor = comment.getUser().getId().equals(user.getId());
        if (!isAuthor && !isAdmin(user)) {
            throw new AccessDeniedException(
                    "You don`t have permissions to access this project"
            );
        }
    }
}
