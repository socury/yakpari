package kr.hs.yakpari.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PermissionApiResponse {

    @JsonProperty("header")
    private Header header;

    @JsonProperty("body")
    private Body body;

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Header {
        @JsonProperty("resultCode")
        private String resultCode;
        @JsonProperty("resultMsg")
        private String resultMsg;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Body {
        @JsonProperty("pageNo")
        private Integer pageNo;
        @JsonProperty("numOfRows")
        private Integer numOfRows;
        @JsonProperty("totalCount")
        private Integer totalCount;
        @JsonProperty("items")
        private List<PermissionItem> items;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PermissionItem {
        @JsonProperty("ITEM_SEQ")
        private String itemSeq;
        @JsonProperty("ITEM_NAME")
        private String itemName;
        @JsonProperty("ENTP_NAME")
        private String entpName;
        @JsonProperty("MAIN_INGR_ENG")
        private String mainIngredientEng;
        @JsonProperty("MAIN_ITEM_INGR")
        private String mainIngredient;
        @JsonProperty("ITEM_INGR_NAME")
        private String ingredientName;
        @JsonProperty("ATC_CODE")
        private String atcCode;
    }
}
