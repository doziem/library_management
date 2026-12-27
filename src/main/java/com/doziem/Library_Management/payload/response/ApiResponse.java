package com.doziem.Library_Management.payload.response;

import lombok.Data;

@Data
public class ApiResponse {

   private boolean status = false;
   private String message;
   private Object data;

   public ApiResponse(boolean status, String message, Object data){
       this.status = status;
       this.message = message;
       this.data = data;
   }

   public ApiResponse(boolean status, String message){
       this.status = status;
       this.message = message;
   }
}
