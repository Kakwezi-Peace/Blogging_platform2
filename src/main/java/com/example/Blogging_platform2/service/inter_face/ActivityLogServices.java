package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.ActivityLog;

import java.util.List;

public interface ActivityLogServices {

    public List<ActivityLog> getAllLogs();
    public ActivityLog getLog(int id) ;
    public ActivityLog createLog(ActivityLog log) ;
    public boolean deleteLog(int id);







}
