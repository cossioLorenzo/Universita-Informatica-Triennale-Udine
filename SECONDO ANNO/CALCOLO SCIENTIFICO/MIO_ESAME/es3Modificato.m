%Lorenzo Cossio 172843
f = @(x)2.^(x);
a = 0;
b=2;
n = 20;
g = 2; %grado polinomio
r = (-0.5+rand(1,n)).';
t = linspace(a,b,n)';
%val_esatti = f(t);
val_perturbati = f(t+r);
A = ones(n,g+1);
for i=2:g+1 
    A(:,i) = t.^(i-1);
end
P = A'*A;
q = A'*val_perturbati;
coeff = P\q

figure;
tt = linspace(0,2,500);
coeff_polyfit = polyfit(t,val_perturbati,2)
plot(tt,f(tt),"-r");
hold on;
%plot(tt,polyval(coeff,tt),"-g");
% Invece di plot(tt,polyval(coeff,tt),"-g"); fai:
plot(tt, coeff(1) + coeff(2)*tt + coeff(3)*(tt.^2), "-g");

%%integrali
RelTol = 1e-8;
function[I] = integraleComposito(g,a,b,n) %a,b=0,1
    h = (b-a)/n;
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I = 2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3));    
end