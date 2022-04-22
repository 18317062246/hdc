package com.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class RoomGroupByFloorView {

    public RoomGroupByFloorView(String _floor, List<RoomView> _rooms){
        floor=_floor;
        rooms=_rooms;
    }




    private Integer buildingID;

    private List<RoomView> rooms;

    private String floor;

    @Data
    @NoArgsConstructor
    public static class RoomView{
        public RoomView(String _roomCode, String _area,Integer _column){
            roomCode=_roomCode;
            area=_area;
            column=_column;
        }

        private Integer column;
        private String roomCode;
        private String area;
    }
}
