import torch


class SimpleCnnModule(torch.nn.Module):
    def __init__(self, num_classes=10):
        super(SimpleCnnModule, self).__init__()
        self.conv1 = torch.nn.Conv2d(3, 32, kernel_size=3, padding=1)
        self.conv2 = torch.nn.Conv2d(32, 64, kernel_size=3, padding=1)
        self.pool = torch.nn.MaxPool2d(2, 2)
        self.fc = torch.nn.Linear(64 * 8 * 8, num_classes)

    def forward(self, x):
        x = self.pool(torch.nn.ReLU()(self.conv1(x)))
        x = self.pool(torch.nn.ReLU()(self.conv2(x)))
        x = x.view(x.size(0), -1)
        x = self.fc(x)
        return x
