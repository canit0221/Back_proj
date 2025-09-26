package com.ssafy.ssafit.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface Controller {
    String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException;
}
