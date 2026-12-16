package com.kittu13.lld.oops;

public enum Size {
    SMALL("1"),MEDIUM("2"), LARGE("3"), EXTRALARGE("4");

    private String size;
    Size(String size){
        this.size = size;
    }


    public String getSize(Size size){
        return switch (size){
            case LARGE -> "large " + size.size;
            case SMALL -> "small " + size.size;
            default -> "invalid";
        };
    }
    public void isvalid(String sa){
    }
    public static void main(String[] args) {
        Size sz = Size.SMALL;
        System.out.println(sz.name());

    }
}
