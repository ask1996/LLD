package com.kittu13.lld.state;

import java.util.List;

public interface State {

    public void clickOnInsertCoin(VendingMachine vendingMachine) throws Exception;
    public void clickOnStartProductSelection(VendingMachine vendingMachine)throws Exception;

    public void insertCoin(Coin coin)throws Exception;
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber)throws Exception;
    public int getChange(VendingMachine vendingMachine)throws Exception;

    public List<Coin> getRefund(VendingMachine vendingMachine)throws Exception;

    public Item dispenseProduct(VendingMachine vendingMachine, int codeNumber)throws Exception;





}
