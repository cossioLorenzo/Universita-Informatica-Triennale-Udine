f = @(x) 2.^(x);
a = 0; b = 2; n = 20; g = 2;
r = -0.5 + rand(n,1); % Genera direttamente in colonna (n x 1)

% Forziamo t ad essere un vettore COLONNA usando il punto-trasposto
t = linspace(a,b,n).'; 
val_perturbati = f(t + r);

% Il TUO ciclo per la matrice A (ora funziona perché t è colonna)
A = ones(n,g+1);
for i=2:g+1 
    A(:,i) = t.^(i-1);
end

P = A'*A;
q = A'*val_perturbati;
coeff = P\q; % coeff(1) = costante, coeff(2) = x, coeff(3) = x^2

% GRAFICO usando solo i tuoi comandi
figure;
tt = linspace(0,2,500);
plot(tt, f(tt), "-r"); % Curva esatta
hold on; grid on;

% Calcoliamo la tua parabola punto per punto senza polyval o flipud
yy = coeff(1) + coeff(2)*tt + coeff(3)*(tt.^2);
plot(tt, yy, "-g"); % La tua parabola ora sarà perfetta!