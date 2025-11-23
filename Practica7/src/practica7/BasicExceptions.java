/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica7;

/**
 *
 * @author luise
 */
class BasicExceptions {
    public int division(int a, int b){
        return a/b;
    }
    
    public void age(int a) throws Exception
    {
        if (a < 0)
            throw new Exception("Algo anda mal");
    }
}
