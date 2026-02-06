package com.example.Blogging_platform2.service.dev;

import com.example.Blogging_platform2.exception.ActivityLogNotFoundException;
import com.example.Blogging_platform2.model.ActivityLog;
import com.example.Blogging_platform2.repository.ActivityLogRepository;
import com.example.Blogging_platform2.service.inter_face.ActivityLogServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Profile("dev")
public class ActivityLogService  implements ActivityLogServices{


    private final ActivityLogRepository repo;

    public ActivityLogService(ActivityLogRepository repo) {
        this.repo = repo;
    }
@Override
    public List<ActivityLog> getAllLogs() {
        return repo.findAll();
    }
    @Override
    public ActivityLog getLog(int id) {
        ActivityLog log = repo.findById(id);
        if (log == null) {
            throw new ActivityLogNotFoundException(id);
        }
        return log;
    }

@Override
    public ActivityLog createLog(ActivityLog log) {
        log.setTimestamp(LocalDateTime.now());
        return repo.save(log);
    }
@Override
    public boolean deleteLog(int id) {
        return repo.delete(id) > 0;
    }
}
