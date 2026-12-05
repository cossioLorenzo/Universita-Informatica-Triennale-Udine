function[I] = fmlCompositaSimpson(f,a,b,n)
h = (b-a)/n;
x = linspace(a,b,n+1);
y_int = f(a+h/2:h:b-h/2);
y = f(x);
I = h/6 * (y(1)+y(end)+2*sum(y(2:end-1)) + 4*sum(y_int));
end