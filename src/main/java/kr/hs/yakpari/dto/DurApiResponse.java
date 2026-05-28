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
public class DurApiResponse {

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
        private List<DurItem> items;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DurItem {
        @JsonProperty("ITEM_SEQ")
        private String itemSeq;
        @JsonProperty("ITEM_NAME")
        private String itemName;
        @JsonProperty("INGR_KOR_NAME")
        private String ingredient;
        @JsonProperty("MIXTURE_ITEM_SEQ")
        private String mixtureItemSeq;
        @JsonProperty("MIXTURE_ITEM_NAME")
        private String mixtureItemName;
        @JsonProperty("MIXTURE_INGR_KOR_NAME")
        private String mixtureIngredient;
        @JsonProperty("PROHBT_CONTENT")
        private String prohibitContent;
        @JsonProperty("EFFECT_NAME")
        private String effectName;
    }
}
