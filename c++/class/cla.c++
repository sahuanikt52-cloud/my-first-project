#include <iostream>
using namespace std;
class base
{
public:
    void show()
    {
        cout << "in show of base" << endl;
    }
};
class drv : public base
{
public:
    void show()
    {
        cout << "in show of dev" << endl;
    }
};

int main()
{
    base *p;
    base b1;
    base d1;
    p = &b1;
    p->show();
    p = &d1;
    p->show();
    return 0;
}
