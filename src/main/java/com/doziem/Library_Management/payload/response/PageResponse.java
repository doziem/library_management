package com.doziem.Library_Management.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponse<T> {
  private  List<T> contents;
  private int pageNumber;
  private int pageSize;
  private Long totalElements;
  private int totalPages;
  private boolean last;
  private boolean first;
  private boolean empty;
 }
