#include <iostream>
using namespace std;
class base
{
public:
    virtual void show()
    {
        cout << "in show of base" << endl;
    }
};
class drv1 : public base
{
public:
    void show()
    {
        cout << "in show of drv" << endl;
    }
};
class drv2 : public drv1
{
public:
    void show()
    {
        cout << "in show of drv 2" << endl;
    }
};

int main()
{
    base *p;
    base b1;
    drv1 d1;
    drv2 d2;
    p = &b1;
    p->show();
    p = &d1;
    p->show();
    p = &d2;
    p->show();
    return 0;
}
