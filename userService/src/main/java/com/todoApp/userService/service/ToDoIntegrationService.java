package com.todoApp.userService.service;

import com.todoApp.userService.DTO.PageResponse;
import com.todoApp.userService.DTO.TaskDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class ToDoIntegrationService {
    private final RestTemplate restTemplate;
    private final String url;

    public ToDoIntegrationService(RestTemplate restTemplate ,
                                  @Value("${todoService.url}") String url) {
        this.restTemplate = restTemplate;
        this.url = url;
    }

    public TaskDTO addTask(TaskDTO taskDTO) {
        return restTemplate.postForObject(url, taskDTO, TaskDTO.class);
    }


    public PageResponse<TaskDTO> getAllTasksByUserId(
            Long userId, int page, int size) {

        String urlTasksByUser = UriComponentsBuilder
                .fromHttpUrl(url)
                .queryParam("userId", userId)
                .queryParam("page", page)
                .queryParam("size", size)
                .toUriString();

        return restTemplate.getForObject(urlTasksByUser, PageResponse.class);
    }


    public TaskDTO getTaskByTitle(String title) {
        String urlForSearch = url + "/search?title=" + title;
        return restTemplate.getForObject(urlForSearch, TaskDTO.class);
    }

    public TaskDTO updateTaskById(Long id, TaskDTO taskDTO) {
        String urlForUpdate = url + "/" + id;
        restTemplate.put(urlForUpdate, taskDTO);
        return taskDTO;
    }

    public void deleteTaskById(Long id) {
        String urlForDelete = url + "/" + id;
        restTemplate.delete(urlForDelete);
    }

}
