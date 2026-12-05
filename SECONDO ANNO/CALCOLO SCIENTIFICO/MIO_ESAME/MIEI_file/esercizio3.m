%Lorenzo Cossio 172843
f = @(x)2.^(x);
a = 0;
b=2;
n = 20;
g = 2; %grado polinomio
r = -0.5+rand(1,n);
t = linspace(a,b,n);
val_esatti = f(t)';
val_perturbati = f(t+r)';
A = ones(n,g+1);
for i=2:g+1 
    A(:,i) = t.^(i-1);
end
A;
P = A'*A;
q = A'*val_perturbati;
coeff = P\q

figure;
tt = linspace(0,2,500);
coeff_polyfit = polyfit(tt,f(tt),2)
plot(tt,f(tt),"-r");
hold on;
plot(tt,polyval(coeff,tt),"-g");

%%integrali
RelTol = 1e-8;
function[I] = integraleComposito(g,a,b,n) %a,b=0,1
    h = (b-a)/n;
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I = 2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3));
    
end

function[I,n, hist] = integraDue(g,a,b)
errore = RelTol+1;
n=2;
hist = Nan(1,30);
hist(1) = 2/3 * g(1/4) -1/3*g(1/2) +2/3*g(3/4);
while errore >= RelTol
    h = (b-a)/n;
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I = h*(2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3)));
    hist(n) = I;
    errore = (hist(n)-hist(n-1))/hist(n-1);
    n = n+1;
end
hist = hist(1:n-1); 
end