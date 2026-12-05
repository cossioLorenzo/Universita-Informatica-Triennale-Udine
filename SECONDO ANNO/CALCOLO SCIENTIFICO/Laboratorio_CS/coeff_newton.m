%trovare i coefficienti di newton
function[a,p] = coeff_newton(x,y,xx)
n = length(x);
a = y;
a(1) = y(1);
for j=2:n
    for i=n:-1:j
        a(i) = (a(i)-a(i-1))/(x(i)-x(i-j+1));
    end
end
p = a(n);
for i=n-1:-1:1
    p = p.*(xx-x(i))+a(i);
end
end