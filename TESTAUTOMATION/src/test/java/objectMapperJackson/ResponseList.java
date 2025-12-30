package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ResponseList {
	  @JsonProperty("total_records")
	    private int totalRecords;
	    
	    @JsonProperty("per_page")
	    private int perPage;
	    
	    @JsonProperty("current_page")
	    private int currentPage;
	    
	    @JsonProperty("total_pages")
	    private int totalPages;
	    
	    @JsonProperty("count")
	    private int count;

	    
	    public int getCount() {
			return count;
		}

		public void setCount(int count) {
			this.count = count;
		}

		@JsonProperty("listvalues")
	    private List<ListValue> listValues;

		public int getTotalRecords() {
			return totalRecords;
		}

		public void setTotalRecords(int totalRecords) {
			this.totalRecords = totalRecords;
		}

		public int getPerPage() {
			return perPage;
		}

		public void setPerPage(int perPage) {
			this.perPage = perPage;
		}

		public int getCurrentPage() {
			return currentPage;
		}

		public void setCurrentPage(int currentPage) {
			this.currentPage = currentPage;
		}

		public int getTotalPages() {
			return totalPages;
		}

		public void setTotalPages(int totalPages) {
			this.totalPages = totalPages;
		}

		public List<ListValue> getListValues() {
			return listValues;
		}

		public void setListValues(List<ListValue> listValues) {
			this.listValues = listValues;
		}

	    // Getters and Setters
	  
}
