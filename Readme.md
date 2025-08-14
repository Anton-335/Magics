                                                                                     Избигание магических чисел

    private static final double Telephone_PRICE = 5555.99;                                                                                 
    private static final double TV_PRICE = 5700.99;
    private static final double OVEN_PRICE = 33000.99;
    private static final double PC_PRICE = 99999.99;
                                                                                     
                                                                                     Применение принципов SOLID:

 

 1.  Single Responsibility Principle : Каждый класс выполняет только одну задачу.

 

 2.  Open/Closed Principle : Классы  Product ,  Cart ,  Store  открыты для расширения, но закрыты для изменений. Например, добавление нового метода фильтрации не требует изменения существующих классов.

 

 3.  Liskov Substitution Principle : В данной структуре не было явного наследования, но классы могут расширяться без изменения интерфейса.

 

 4.  Interface Segregation Principle : Каждый класс имеет свой интерфейс, и пользователи могут использовать только необходимый функционал.

 

 5.  Dependency Inversion Principle :  StoreApp  зависит от абстракций, а не от конкретных реализаций, через интерфейсы классов.